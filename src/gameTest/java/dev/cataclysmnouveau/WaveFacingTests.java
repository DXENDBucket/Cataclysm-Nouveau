package dev.cataclysmnouveau;

import com.github.L_Ender.cataclysm.entity.effect.Wave_Entity;
import com.hollingsworth.arsnouveau.api.spell.*;
import com.hollingsworth.arsnouveau.common.entity.*;
import com.hollingsworth.arsnouveau.common.spell.method.MethodProjectile;
import dev.arsconflux.api.execution.ExecutionSessions;
import dev.arsconflux.api.projectile.*;
import dev.cataclysmnouveau.casting.ManagedProjectile;
import net.minecraft.gametest.framework.*;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.gametest.*;
import java.util.UUID;

@GameTestHolder("cataclysm_wave_facing") @PrefixGameTestTemplate(false)
public final class WaveFacingTests {
    private static ServerPlayer player(GameTestHelper h) {
        var p=new ServerPlayer(h.getLevel().getServer(),h.getLevel(),new com.mojang.authlib.GameProfile(UUID.randomUUID(),"WaveTest"),net.minecraft.server.level.ClientInformation.createDefault());
        var connection=new net.minecraft.network.Connection(net.minecraft.network.protocol.PacketFlow.SERVERBOUND);
        new io.netty.channel.embedded.EmbeddedChannel(connection);
        p.connection=new net.minecraft.server.network.ServerGamePacketListenerImpl(h.getLevel().getServer(),connection,p,net.minecraft.server.network.CommonListenerCookie.createInitial(p.getGameProfile(),false)) {
            @Override public void send(net.minecraft.network.protocol.Packet<?> packet){}
            @Override public void send(net.minecraft.network.protocol.Packet<?> packet,net.minecraft.network.PacketSendListener listener){}
        };
        p.setGameMode(GameType.CREATIVE);p.setNoGravity(true);p.setPos(h.absoluteVec(new Vec3(4,100,4)));h.getLevel().addNewPlayer(p);return p;
    }
    private static SpellResolver resolver(ServerPlayer p) {
        var r=new SpellResolver(SpellContext.fromEntity(new Spell(MethodProjectile.INSTANCE,GlyphCatalog.WAVE),p,ItemStack.EMPTY));
        r.spellContext.nextPart();return r;
    }
    private static Wave_Entity convert(GameTestHelper h,EntityProjectileSpell carrier) {
        h.assertTrue(ProjectileDispatch.convert(carrier),"Real Core projectile dispatch accepts wave");
        return h.getLevel().getEntitiesOfClass(Wave_Entity.class,carrier.getBoundingBox().inflate(20),
                w->((ManagedProjectile)w).confluxTrajectory()==carrier).stream().findFirst().orElseThrow();
    }
    private static void facing(GameTestHelper h,Wave_Entity wave,Vec3 motion) {
        double yaw=Math.toRadians(wave.getYRot());var nativeForward=new Vec3(-Math.sin(yaw),0,Math.cos(yaw));
        h.assertTrue(nativeForward.dot(motion.multiply(1,0,1).normalize())>.999,
                "Native wave/model forward must follow actual horizontal motion: yaw="+wave.getYRot()+", motion="+motion);
        h.assertTrue(Math.abs(wave.getYRot()-wave.yRotO)<=180.01,"Renderer interpolates the short turn across yaw wrap");
    }
    @GameTest(template="empty",timeoutTicks=40)
    public static void normalWavesRetainAllFourNativeTravelDirections(GameTestHelper h) {
        var p=player(h);
        try {
            for(var direction:new Vec3[]{new Vec3(1,0,0),new Vec3(-1,0,0),new Vec3(0,0,1),new Vec3(0,0,-1)}) {
                var carrier=new EntityProjectileSpell(h.getLevel(),resolver(p));carrier.setPos(p.position().add(0,2,5));carrier.setDeltaMovement(direction);
                var wave=convert(h,carrier);wave.setNoGravity(true);facing(h,wave,direction);
                var before=wave.position();wave.tick();facing(h,wave,direction);
                h.assertTrue(wave.position().subtract(before).dot(direction)>0,"Native wave still moves forward");
                wave.discard();ExecutionSessions.tick();
            }
            h.succeed();
        } finally {p.discard();ExecutionSessions.tick();}
    }
    private static final class TurningCarrier extends EntityProjectileSpell {
        Vec3 motion;
        TurningCarrier(ServerPlayer p,SpellResolver r){super(p.level(),r);}
        @Override public void tick(){setPos(position().add(motion));setDeltaMovement(motion);}
    }
    @GameTest(template="empty",timeoutTicks=40)
    public static void arsDrivenWavesFollowTurnsAndRemainStableForVerticalMotion(GameTestHelper h) {
        var p=player(h);
        try {
            var r=resolver(p);CarrierRegistry.bind(r,CarrierRegistry.id("ars_nouveau:glyph_orbit"));
            var carrier=new TurningCarrier(p,r);carrier.setPos(p.position().add(0,2,5));carrier.motion=new Vec3(1,0,0);carrier.setDeltaMovement(carrier.motion);
            var wave=convert(h,carrier);facing(h,wave,carrier.motion);
            for(double angle:new double[]{90,-90,0,180,45,-45,170,-170}) {
                double radians=Math.toRadians(angle);carrier.motion=new Vec3(-Math.sin(radians),.2,Math.cos(radians));
                var before=carrier.position();wave.tick();ExecutionSessions.tick();
                h.assertTrue(wave.position().distanceTo(carrier.position())<.0001&&wave.position().distanceTo(before.add(carrier.motion))<.0001,
                        "Orientation correction does not change Ars movement");
                facing(h,wave,carrier.motion);
            }
            float yaw=wave.getYRot();carrier.motion=new Vec3(0,1,0);wave.tick();ExecutionSessions.tick();
            h.assertTrue(Math.abs(Mth.wrapDegrees(wave.getYRot()-yaw))<.001,"Vertical motion preserves the last horizontal facing");
            wave.discard();ExecutionSessions.tick();h.succeed();
        } finally {p.discard();ExecutionSessions.tick();}
    }
    @GameTest(template="empty",timeoutTicks=40)
    public static void actualOrbitWaveFacesItsNativeArsTangent(GameTestHelper h) {
        var p=player(h);
        try {
            var carrier=new EntityOrbitProjectile(h.getLevel(),resolver(p),p);carrier.setPos(p.position().add(0,2,5));
            var wave=convert(h,carrier);
            for(int i=0;i<8;i++){wave.tick();ExecutionSessions.tick();facing(h,wave,wave.getDeltaMovement());}
            wave.discard();ExecutionSessions.tick();h.succeed();
        } finally {p.discard();ExecutionSessions.tick();}
    }
}
