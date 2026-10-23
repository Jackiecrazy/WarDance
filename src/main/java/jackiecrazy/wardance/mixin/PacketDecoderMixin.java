package jackiecrazy.wardance.mixin;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import jackiecrazy.wardance.WarDance;
import net.minecraft.network.PacketDecoder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(PacketDecoder.class)
public class PacketDecoderMixin {

    private static int readVarInt(ByteBuf buf) {
        int result = 0;
        int shift = 0;

        while (true) {
            byte b = buf.readByte();
            result |= (b & 0x7F) << shift;

            if ((b & 0x80) == 0) {
                return result;
            }

            shift += 7;

            if (shift >= 32) {
                throw new IllegalStateException("VarInt too big");
            }
        }
    }

    @Inject(
            method = "decode",
            at = @At("HEAD")
    )
    private void wardance$debugIncomingPacket(
            ChannelHandlerContext context,
            ByteBuf buffer,
            List<Object> objects,
            CallbackInfo ci
    ) {
        int size = buffer.readableBytes();

        if (size == 527) {
            ByteBuf copy = buffer.duplicate();

            int packetId = readVarInt(copy);

            if (packetId == 82) {
                WarDance.LOGGER.error("=== FOUND PACKET 82 ===");
                //WarDance.LOGGER.error("name={}", ((PacketSetAccessor<?>) (Object)context.channel().attr(Connection.ATTRIBUTE_PROTOCOL).get()).getIdToDeserializer());
                WarDance.LOGGER.error("size={}", size);
                WarDance.LOGGER.error("readerIndex={}", buffer.readerIndex());
                WarDance.LOGGER.error("writerIndex={}", buffer.writerIndex());
                WarDance.LOGGER.error("hex={}", ByteBufUtil.hexDump(copy));
            }
        }
    }
}