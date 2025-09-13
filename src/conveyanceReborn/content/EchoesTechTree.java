package conveyanceReborn.content;

import mindustry.content.Blocks;
import mindustry.content.Items;
import mindustry.content.TechTree;
import mindustry.content.TechTree.TechNode;
import mindustry.content.UnitTypes;
import mindustry.ctype.UnlockableContent;
import mindustry.type.ItemStack;

public class EchoesTechTree {
	private static TechNode context;

    // auto-cost if requirements == null
    public static TechNode node(UnlockableContent content, Runnable children){
        return node(content, null, children);
    }

    public static TechNode node(UnlockableContent content, ItemStack[] requirements, Runnable children){
        TechNode node = ConveyanceTechTreeHelper.autoCostNode(context, content, requirements);

        TechNode prev = context;
        context = node;
        children.run();
        context = prev;

        return node;
    }

    public static TechNode node(UnlockableContent content){
        return node(content, () -> {});
    }

    /** Entry point for appending under an existing vanilla node. */
    public static void append(UnlockableContent parent, Runnable children){
        TechNode prev = context;
        context = TechTree.all.find(n -> n.content == parent);
        children.run();
        context = prev;
    }

    public static void load(){
        EchoesTechTree.append(Blocks.turbineCondenser, () -> {
        	EchoesTechTree.node(EchoesBlocks.enhancedVentCondenser, () -> {
            	EchoesTechTree.node(EchoesBlocks.hyperVentCondenser, () -> {
                    EchoesTechTree.node(EchoesBlocks.enhancedScathe, () -> {});
            		});
            	});
            EchoesTechTree.node(EchoesBlocks.enhancedTurbineCondenser, () -> {
                EchoesTechTree.node(EchoesBlocks.hyperTurbineCondenser, () -> {
                    EchoesTechTree.node(EchoesBlocks.superfluousTurbineCondenser, () -> {});
                    });
                });
        });
        EchoesTechTree.append(Blocks.beamNode, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedBeamNode, () -> {
                EchoesTechTree.node(EchoesBlocks.enhancedBeamTower, () -> {
                    EchoesTechTree.node(EchoesBlocks.enhancedBeamRelay, () -> {});
                    EchoesTechTree.node(EchoesBlocks.enhancedBeamLink, () -> {});
                    });
                });
        });
        EchoesTechTree.append(Blocks.beamNode, () -> {
            EchoesTechTree.node(EchoesBlocks.beamRelay, () -> {});
        });
        EchoesTechTree.append(Blocks.largePayloadMassDriver, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedLargePayloadMassDriver, () -> {});
        });
        EchoesTechTree.append(Blocks.siliconArcFurnace, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedSiliconArcFurnace, () -> {
                EchoesTechTree.node(EchoesBlocks.hyperSiliconArcFurnace, () -> {
                	EchoesTechTree.node(EchoesBlocks.superfluousSiliconArcFurnace, () -> {});
                	});
                });
        });
        EchoesTechTree.append(Blocks.plasmaBore, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedPlasmaBore, () -> {
                EchoesTechTree.node(EchoesBlocks.hyperPlasmaBore, () -> {
                	EchoesTechTree.node(EchoesBlocks.superfluousPlasmaBore, () -> {});
                	});
                });
        });
        EchoesTechTree.append(Blocks.surgeCrucible, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedSurgeCrucible, () -> {});
        });
        EchoesTechTree.append(Blocks.scathe, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedScathe, () -> {});
        });
        EchoesTechTree.append(UnitTypes.merui, () -> {
            EchoesTechTree.node(EchoesUnitTypes.enhancedMerui, () -> {});
        });
        EchoesTechTree.append(Blocks.mechFabricator, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedMechFabricator, () -> {});
        });
    }
}