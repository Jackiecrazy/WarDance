package jackiecrazy.wardance.networking.sync;

import jackiecrazy.wardance.capability.aerial.AerialModeData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class UpdateAerialStallPacket {
    int e, time;

    public UpdateAerialStallPacket(int ent, int ticks) {
        e = ent;
        time = ticks;
    }

    public static class Encoder implements BiConsumer<UpdateAerialStallPacket, FriendlyByteBuf> {

        @Override
        public void accept(UpdateAerialStallPacket updateClientResourcePacket, FriendlyByteBuf packetBuffer) {
            packetBuffer.writeInt(updateClientResourcePacket.e);
            packetBuffer.writeInt(updateClientResourcePacket.time);
        }
    }

    public static class Decoder implements Function<FriendlyByteBuf, UpdateAerialStallPacket> {

        @Override
        public UpdateAerialStallPacket apply(FriendlyByteBuf packetBuffer) {
            return new UpdateAerialStallPacket(packetBuffer.readInt(),  packetBuffer.readInt());
        }
    }

    public static class Handler implements BiConsumer<UpdateAerialStallPacket, Supplier<NetworkEvent.Context>> {

        @Override
        public void accept(UpdateAerialStallPacket pkt, Supplier<NetworkEvent.Context> contextSupplier) {
            contextSupplier.get().enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
                ClientLevel world = Minecraft.getInstance().level;
                if (world != null) {
                    Entity entity = world.getEntity(pkt.e);
                    if (entity != null) {
                        AerialModeData.getCap(entity).setStallFrames(pkt.time);
                    }
                }
            }));
            contextSupplier.get().setPacketHandled(true);
        }
    }
}
