package io.silvicky.logger.mixin;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.ParseBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static io.silvicky.logger.MyLogger.cmdLogger;

@Mixin(Commands.class)
public class CommandsMixin
{
    @Inject(method = "performCommand",at= @At(value = "HEAD"))
    private static void inject1(CommandSourceStack source, ParseBox.Result parseResult, String command, CallbackInfo ci)
    {
        if(source.getTextName().equals("@"))return;
        cmdLogger.info(String.format("%s: %s",source.getTextName(),command));
    }
}
