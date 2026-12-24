package yungando.tooltiptoggles.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import yungando.tooltiptoggles.TooltipToggles;

import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

@Mixin(CreativeModeInventoryScreen.class)
public class CreativeInventoryMixin {
  // private final SlotWidget.TooltipProvider tooltipProvider = (slot, item) -> { }
  @WrapWithCondition(method = "lambda$new$4", at = @At(value = "INVOKE", target = "Ljava/util/List;add(ILjava/lang/Object;)V"))
  private boolean TooltipToggles$hideCreativeCategories(List<?> instance, int i, Object e) {
    return !TooltipToggles.config.hideCreativeCategories();
  }

  // this.visibleTags.forEach(tag -> { })
  @WrapWithCondition(method = "lambda$new$4", at = @At(value = "INVOKE", target = "Ljava/util/Set;forEach(Ljava/util/function/Consumer;)V"))
  private static boolean TooltipToggles$hideCreativeTags(Set<?> instance, Consumer<?> consumer) {
    return !TooltipToggles.config.hideCreativeTags();
  }
}
