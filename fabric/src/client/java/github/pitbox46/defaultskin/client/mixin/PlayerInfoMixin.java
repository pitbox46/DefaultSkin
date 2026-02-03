package github.pitbox46.defaultskin.client.mixin;

import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerInfo.class)
public class PlayerInfoMixin {
    @Inject(method = "getSkin", at = @At("HEAD"), cancellable = true)
    private void setSkinDefault(CallbackInfoReturnable<PlayerSkin> cir) {
        var steveSkin = new PlayerSkin(
                ResourceLocation.fromNamespaceAndPath("minecraft","textures/entity/player/wide/steve.png"),
                null,
                null,
                null,
                PlayerSkin.Model.WIDE,
                true
        );
        cir.setReturnValue(steveSkin);
    }
}
