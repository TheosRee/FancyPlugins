package de.oliver.fancysitula.versions.v1_21_11.packets;

import de.oliver.fancysitula.api.utils.reflections.ReflectionUtils;
import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import org.junit.jupiter.api.Test;

class ClientboundAnimatePacketImplTest {

    @Test
    void anfange() {
        FriendlyByteBuf buffer = new FriendlyByteBuf(Unpooled.buffer(6));
        buffer.writeVarInt(100_000_000);
        buffer.writeByte(1);
        System.out.println(buffer.capacity());

        FriendlyByteBuf buffer2 = new FriendlyByteBuf(Unpooled.buffer());
        buffer2.writeVarInt(100_000_000);
        buffer2.writeByte(1);
        System.out.println(buffer2.capacity());
    }

    @Test
    void a() {
        for (int i = 0; i < 100_000; i++) {
            Object o = createPacket1(i, 1);
        }
        a1(1_000_000);
        a1(10_000_000);
    }

    void a1(int amount) {
        long start = System.currentTimeMillis();
        for (int i = 0; i < amount; i++) {
            Object o = createPacket1(i, 1);
        }
        long end = System.currentTimeMillis();
        System.out.println("One: " + (end - start));
    }

    @Test
    void b() {
        for (int i = 0; i < 100_000; i++) {
            Object o = createPacket2(i, 1);
        }
        b1(1_000_000);
        b1(10_000_000);
    }

    void b1(int amount) {
        long start = System.currentTimeMillis();
        for (int i = 0; i < amount; i++) {
            Object o = createPacket2(i, 1);
        }
        long end = System.currentTimeMillis();
        System.out.println("Two: " + (end - start));
    }

    @Test
    void c() {
        for (int i = 0; i < 100_000; i++) {
            Object o = createPacketRefl(i, 1);
        }
        c1(1_000_000);
        c1(10_000_000);
    }

    void c1(int amount) {
        long start = System.currentTimeMillis();
        for (int i = 0; i < amount; i++) {
            Object o = createPacketRefl(i, 1);
        }
        long end = System.currentTimeMillis();
        System.out.println("Reflection: " + (end - start));
    }

    Object createPacket1(int entityId, int animationId) {
        FriendlyByteBuf buffer = new FriendlyByteBuf(Unpooled.buffer(6));
        buffer.writeVarInt(entityId);
        buffer.writeByte(animationId);
        return ClientboundAnimatePacket.STREAM_CODEC.decode(buffer);
    }

    Object createPacket2(int entityId, int animationId) {
        FriendlyByteBuf buffer = new FriendlyByteBuf(Unpooled.buffer());
        buffer.writeVarInt(entityId);
        buffer.writeByte(animationId);
        return ClientboundAnimatePacket.STREAM_CODEC.decode(buffer);
    }

    Object createPacketRefl(int entityId, int animationId) {
        ClientboundAnimatePacket packet = null;
        try {
            packet = ReflectionUtils.createUnsafeInstance(ClientboundAnimatePacket.class);
            ReflectionUtils.setFinalField(packet, "id", entityId);
            ReflectionUtils.setFinalField(packet, "action", animationId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return packet;
    }
}
