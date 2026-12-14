package de.oliver.fancysitula.versions.v1_21_11.packets;

import de.oliver.fancysitula.api.entities.FS_RealPlayer;
import de.oliver.fancysitula.api.packets.FS_ClientboundAnimatePacket;
import de.oliver.fancysitula.versions.v1_21_11.utils.VanillaPlayerAdapter;
import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.server.level.ServerPlayer;

public class ClientboundAnimatePacketImpl extends FS_ClientboundAnimatePacket {

    public ClientboundAnimatePacketImpl(int entityId, int animationId) {
        super(entityId, animationId);
    }

    @Override
    public Object createPacket() {
        FriendlyByteBuf buffer = new FriendlyByteBuf(Unpooled.buffer(5));
        buffer.writeVarInt(entityId);
        buffer.writeByte(animationId);
        return ClientboundAnimatePacket.STREAM_CODEC.decode(buffer);
    }

    @Override
    public void sendPacketTo(FS_RealPlayer player) {
        ClientboundAnimatePacket packet = (ClientboundAnimatePacket) createPacket();
        ServerPlayer vanillaPlayer = VanillaPlayerAdapter.asVanilla(player.getBukkitPlayer());
        vanillaPlayer.connection.send(packet);
    }
}
