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
        EchoesTechTree.append(Items.carbide, () -> {
        	EchoesTechTree.node(EchoesItems.perialight, () -> {});
        });
        EchoesTechTree.append(Blocks.carbideWall, () -> {
        	EchoesTechTree.node(EchoesWalls.perialightWall, () -> {});
        });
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
            EchoesTechTree.node(EchoesBlocks.beamRelay, () -> {});
            EchoesTechTree.node(EchoesBlocks.enhancedBeamNode, () -> {
                EchoesTechTree.node(EchoesBlocks.enhancedBeamTower, () -> {
                    EchoesTechTree.node(EchoesBlocks.enhancedBeamRelay, () -> {});
                    EchoesTechTree.node(EchoesBlocks.enhancedBeamLink, () -> {});
                    });
                });
        });
        EchoesTechTree.append(Blocks.largePayloadMassDriver, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedLargePayloadMassDriver, () -> {
            	EchoesTechTree.node(EchoesBlocks.hyperLargePayloadMassDriver, () -> {});
            });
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
        EchoesTechTree.append(Blocks.cliffCrusher, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedCliffCrusher, () -> {
                EchoesTechTree.node(EchoesBlocks.hyperCliffCrusher, () -> {
                	EchoesTechTree.node(EchoesBlocks.superfluousCliffCrusher, () -> {});
                	});
                });
        });
        EchoesTechTree.append(Blocks.surgeConveyor, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedSurgeConveyor, () -> {});
        });
        EchoesTechTree.append(Blocks.reinforcedContainer, () -> {
        	EchoesTechTree.node(EchoesBlocks.enhancedReinforcedContainer, () -> {
				EchoesTechTree.node(EchoesBlocks.hyperReinforcedContainer, () -> {
					EchoesTechTree.node(EchoesBlocks.superfluousReinforcedContainer, () -> {});
					});
				});
        });
        EchoesTechTree.append(Blocks.ductUnloader, () -> {
        	EchoesTechTree.node(EchoesBlocks.enhancedDuctUnloader, () -> {
				EchoesTechTree.node(EchoesBlocks.hyperDuctUnloader, () -> {
					EchoesTechTree.node(EchoesBlocks.superfluousDuctUnloader, () -> {});
					});
				});
        });
        EchoesTechTree.append(Blocks.eruptionDrill, () -> {
        	EchoesTechTree.node(EchoesBlocks.enhancedEruptionDrill, () -> {
				EchoesTechTree.node(EchoesBlocks.hyperEruptionDrill, () -> {
					EchoesTechTree.node(EchoesBlocks.superfluousEruptionDrill, () -> {});
					});
				});
        });
        EchoesTechTree.append(Blocks.surgeCrucible, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedSurgeCrucible, () -> {});
            EchoesTechTree.node(EchoesBlocks.perialiticResynthesizer, () -> {});
        });
        EchoesTechTree.append(Blocks.scathe, () -> { // THIS DOESN'T WORK, ANUKEN, WHY YOU-
            EchoesTechTree.node(EchoesBlocks.enhancedScathe, () -> {}); // Imma still keep it tho just in case.
        });
        EchoesTechTree.append(Blocks.mechFabricator, () -> {
            EchoesTechTree.node(EchoesBlocks.enhancedMechFabricator, () -> {
                EchoesTechTree.node(EchoesUnitTypes.enhancedMerui, () -> {});
                });
        });
        EchoesTechTree.append(Blocks.mechRefabricator, () -> {
            EchoesTechTree.node(EchoesBlocks.cleroiFabricator, () -> {});
            EchoesTechTree.node(EchoesBlocks.enhancedMechRefabricator, () -> {
                EchoesTechTree.node(EchoesUnitTypes.enhancedCleroi, () -> {});
                EchoesTechTree.node(EchoesBlocks.enhancedCleroiFabricator, () -> {});
            });
        });
        EchoesTechTree.append(Blocks.primeRefabricator, () -> {
            EchoesTechTree.node(EchoesBlocks.anthicusFabricator, () -> {});
            EchoesTechTree.node(EchoesBlocks.enhancedPrimeRefabricator, () -> {
                EchoesTechTree.node(EchoesUnitTypes.enhancedAnthicus, () -> {});
                EchoesTechTree.node(EchoesBlocks.enhancedAnthicusFabricator, () -> {});
                });
        });
        /*
        // Enhanced Walls and Doors
        EchoesTechTree.append(Blocks.berylliumWall, () -> {
        	EchoesTechTree.node(EchoesWalls.enhancedBerylliumWall, () -> {
        		EchoesTechTree.node(EchoesWalls.enhancedBerylliumWallLarge, () -> {});
        		EchoesTechTree.node(EchoesWalls.enhancedTungstenWall, () -> {
        			EchoesTechTree.node(EchoesWalls.enhancedTungstenWallLarge, () -> {
        				EchoesTechTree.node(EchoesWalls.enhancedBlastDoor, () -> {});
        			});
        			EchoesTechTree.node(EchoesWalls.enhancedReinforcedSurgeWall, () -> {
        				EchoesTechTree.node(EchoesWalls.enhancedReinforcedSurgeWallLarge, () -> {
        					EchoesTechTree.node(EchoesWalls.enhancedShieldedWall, () -> {});
        				});
        			});
        			EchoesTechTree.node(EchoesWalls.enhancedCarbideWall, () -> {
        				EchoesTechTree.node(EchoesWalls.enhancedCarbideWallLarge, () -> {});
        			});
        		});
			});
        });
        // Hyper Walls and Doors
        EchoesTechTree.append(EchoesWalls.enhancedBerylliumWall, () -> {
			EchoesTechTree.node(EchoesWalls.hyperBerylliumWall, () -> {
				EchoesTechTree.node(EchoesWalls.hyperBerylliumWallLarge, () -> {});
				EchoesTechTree.node(EchoesWalls.hyperTungstenWall, () -> {
					EchoesTechTree.node(EchoesWalls.hyperTungstenWallLarge, () -> {
						EchoesTechTree.node(EchoesWalls.hyperBlastDoor, () -> {});
					});
					EchoesTechTree.node(EchoesWalls.hyperReinforcedSurgeWall, () -> {
						EchoesTechTree.node(EchoesWalls.hyperReinforcedSurgeWallLarge, () -> {
							EchoesTechTree.node(EchoesWalls.hyperShieldedWall, () -> {});
						});
					});
					EchoesTechTree.node(EchoesWalls.hyperCarbideWall, () -> {
						EchoesTechTree.node(EchoesWalls.hyperCarbideWallLarge, () -> {});
					});
				});
			});
		});
        // Superfluous Walls and Doors
		EchoesTechTree.append(EchoesWalls.hyperBerylliumWall, () -> {
			EchoesTechTree.node(EchoesWalls.superfluousBerylliumWall, () -> {
				EchoesTechTree.node(EchoesWalls.superfluousBerylliumWallLarge, () -> {});
				EchoesTechTree.node(EchoesWalls.superfluousTungstenWall, () -> {
					EchoesTechTree.node(EchoesWalls.superfluousTungstenWallLarge, () -> {
						EchoesTechTree.node(EchoesWalls.superfluousBlastDoor, () -> {});
					});
					EchoesTechTree.node(EchoesWalls.superfluousReinforcedSurgeWall, () -> {
						EchoesTechTree.node(EchoesWalls.superfluousReinforcedSurgeWallLarge, () -> {
							EchoesTechTree.node(EchoesWalls.superfluousShieldedWall, () -> {});
						});
					});
					EchoesTechTree.node(EchoesWalls.superfluousCarbideWall, () -> {
						EchoesTechTree.node(EchoesWalls.superfluousCarbideWallLarge, () -> {});
					});
				});
			});
		});
        */
		// Turrets
		EchoesTechTree.append(Blocks.breach, () -> {
			EchoesTechTree.node(EchoesTurrets.cheapBreach, () -> {});
			EchoesTechTree.node(EchoesTurrets.cheapDiffuse, () -> {});
			EchoesTechTree.node(EchoesTurrets.enhancedBreach, () -> {
				EchoesTechTree.node(EchoesTurrets.hyperBreach, () -> {
					EchoesTechTree.node(EchoesTurrets.superfluousBreach, () -> {
						EchoesTechTree.node(EchoesTurrets.perialiticBreach, () -> {});
					});
				});
				EchoesTechTree.node(EchoesTurrets.enhancedDiffuse, () -> {
					EchoesTechTree.node(EchoesTurrets.hyperDiffuse, () -> {
						EchoesTechTree.node(EchoesTurrets.superfluousDiffuse, () -> {
							EchoesTechTree.node(EchoesTurrets.perialiticDiffuse, () -> {});
						});
					});
				});
			});
		});
    }
}