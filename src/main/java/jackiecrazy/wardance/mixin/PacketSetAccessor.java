package jackiecrazy.wardance.mixin;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;
import java.util.function.Function;

@org.spongepowered.asm.mixin.Mixin(targets = "net.minecraft.network.ConnectionProtocol$PacketSet")
public interface PacketSetAccessor<T extends PacketListener> {
    @Accessor
    List<Function<FriendlyByteBuf, ? extends Packet<T>>> getIdToDeserializer();
}
