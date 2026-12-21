/*
 * Copyright (c) Notebot.
 */

package com.notebot.mixin;

import com.notebot.NotebotCommand;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class ClientPacketListenerMixin {
    @Inject(method = "handleSoundEvent", at = @At("TAIL"))
    private void onPlaySound(ClientboundSoundPacket packet, CallbackInfo ci) {
        Identifier soundId = BuiltInRegistries.SOUND_EVENT.getKey(packet.getSound().value());
        if (soundId != null && soundId.getPath().contains("note_block")) {
            NotebotCommand.onNoteBlockSound(packet);
        }
    }
}
