package com.aetherium.imagenes;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/** UTF-8 JSON payload shared by catalog requests and server responses. */
public record AetheriumCatalogPayload(String json) implements CustomPacketPayload {
    public static final Type<AetheriumCatalogPayload> ID =
            new Type<>(ResourceLocation.fromNamespaceAndPath("aetherium", "data"));
    public static final StreamCodec<RegistryFriendlyByteBuf, AetheriumCatalogPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.STRING_UTF8, AetheriumCatalogPayload::json, AetheriumCatalogPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
