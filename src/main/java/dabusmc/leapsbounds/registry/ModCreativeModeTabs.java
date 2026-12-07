package dabusmc.leapsbounds.registry;

import dabusmc.leapsbounds.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs
{

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Reference.MOD_ID);

    public static final Supplier<CreativeModeTab> LEAPS_TAB = CREATIVE_MODE_TABS.register("leapsandbounds_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.LINKER.get()))
                    .title(Component.translatable("creativetab.leapsandbounds.leapsandbounds_tab"))
                    .displayItems(getDisplayItems())
                    .build());

    public static void register(IEventBus bus)
    {
        CREATIVE_MODE_TABS.register(bus);
    }

    private static CreativeModeTab.DisplayItemsGenerator getDisplayItems()
    {
        return ((itemDisplayParameters, output) -> {
            output.accept(ModBlocks.GATEWAY);
            output.accept(ModBlocks.ENERGIZING_ROD);

            output.accept(ModItems.LINKER);
        });
    }

}
