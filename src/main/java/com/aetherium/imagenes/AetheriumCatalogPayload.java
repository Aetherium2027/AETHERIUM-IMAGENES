package com.aetherium.imagenes;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

/** UTF-8 JSON payload shared by catalog requests and server responses. */
public record AetheriumCatalogPayload(String json) implements CustomPayload {
    public static final Id<AetheriumCatalogPayload> ID =
            new Id<>(Identifier.of("aetherium", "data"));
    public static final PacketCodec<RegistryByteBuf, AetheriumCatalogPayload> CODEC =
            PacketCodec.tuple(PacketCodecs.STRING, AetheriumCatalogPayload::json, AetheriumCatalogPayload::new);

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
