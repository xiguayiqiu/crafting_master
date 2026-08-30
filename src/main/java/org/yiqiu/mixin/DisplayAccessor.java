package org.yiqiu.mixin;

import com.mojang.math.Transformation;
import net.minecraft.world.entity.Display;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Display.class)
public interface DisplayAccessor {
    @Invoker("setTransformation")
    void crafting_master$setTransformation(Transformation transformation);

    @Invoker("setBillboardConstraints")
    void crafting_master$setBillboardConstraints(Display.BillboardConstraints billboardConstraints);

    @Invoker("setGlowColorOverride")
    void crafting_master$setGlowColorOverride(int glowColorOverride);
}
