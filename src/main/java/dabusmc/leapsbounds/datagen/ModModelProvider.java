package dabusmc.leapsbounds.datagen;

import dabusmc.leapsbounds.Reference;
import dabusmc.leapsbounds.registry.ModBlocks;
import dabusmc.leapsbounds.registry.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider
{
    public ModModelProvider(PackOutput output)
    {
        super(output, Reference.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels)
    {
        itemModels.generateFlatItem(ModItems.LINKER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        blockModels.createTrivialCube(ModBlocks.GATEWAY.get());
        blockModels.createTrivialCube(ModBlocks.ENERGIZING_ROD.get());
        blockModels.createTrivialCube(ModBlocks.CREATIVE_POWER_BANK.get());
    }
}
