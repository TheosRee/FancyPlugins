package de.oliver.fancysitula.versions.v1_21_11.packets;

import de.oliver.fancysitula.api.entities.FS_RealPlayer;
import de.oliver.fancysitula.api.packets.FS_ClientboundRotateHeadPacket;
import de.oliver.fancysitula.api.utils.AngelConverter;
import de.oliver.fancysitula.versions.v1_21_11.utils.VanillaPlayerAdapter;
import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundRotateHeadPacket;
import net.minecraft.server.level.ServerPlayer;

public class ClientboundRotateHeadPacketImpl extends FS_ClientboundRotateHeadPacket {

    public ClientboundRotateHeadPacketImpl(int entityId, float headYaw) {
        super(entityId, headYaw);
    }

    @Override
    public Object createPacket() {
        FriendlyByteBuf buffer = new FriendlyByteBuf(Unpooled.buffer(5));
        buffer.writeVarInt(entityId);
        buffer.writeByte(AngelConverter.degreesToVanillaByte(headYaw));
        return ClientboundRotateHeadPacket.STREAM_CODEC.decode(buffer);
    }

    @Override
    public void sendPacketTo(FS_RealPlayer player) {
        ClientboundRotateHeadPacket packet = (ClientboundRotateHeadPacket) createPacket();

        ServerPlayer vanillaPlayer = VanillaPlayerAdapter.asVanilla(player.getBukkitPlayer());
        vanillaPlayer.connection.send(packet);
    }
}
