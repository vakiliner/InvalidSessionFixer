package vakiliner.invalidsessionfixer.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.client.multiplayer.ClientHandshakePacketListenerImpl;
import net.minecraft.network.chat.Component;

@Mixin(ClientHandshakePacketListenerImpl.class)
public class ClientHandshakePacketListenerImplMixin {
	@Inject(method = "authenticateServer", at = @At("RETURN"), cancellable = true)
	void authenticateServer(CallbackInfoReturnable<Component> callbackInfo) {
		callbackInfo.setReturnValue(null);
	}
}
