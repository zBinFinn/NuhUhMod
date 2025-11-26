package com.zbinfinn.nuhuhmod.mixin;

import com.zbinfinn.nuhuhmod.NuhUhMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.LastSeenMessages;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.time.Instant;

@Mixin(ClientCommonPacketListenerImpl.class)
public class MixinClientCommonPlayNetworkHandler {
    @Inject(method="send", at = @At("HEAD"), cancellable = true)
    void NuhUhMod$send(Packet<?> packet, CallbackInfo ci) {
        if (packet instanceof ServerboundChatPacket(String message, Instant timeStamp, long salt, MessageSignature signature, LastSeenMessages.Update lastSeenMessages)) {
            for (String badWord : NuhUhMod.BAD_WORDS) {
                if (message.contains(badWord)) {
                    assert Minecraft.getInstance().player != null;
                    Minecraft.getInstance().player.displayClientMessage(Component.literal("Nuh uh (%s)".formatted(badWord)), false);
                    ci.cancel();
                    return;
                }
            }
        }
    }
}
