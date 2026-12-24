package com.thevoice;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record VoiceText(String order) implements CustomPacketPayload {
    public static final Type<VoiceText> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath("thevoice", "text"));
    public static final StreamCodec<RegistryFriendlyByteBuf, VoiceText> CODEC =
            StreamCodec.composite(ByteBufCodecs.STRING_UTF8, VoiceText::order, VoiceText::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
