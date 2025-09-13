package conveyanceReborn.content;

import arc.graphics.Color;
import mindustry.content.Blocks;
import mindustry.content.Planets;
import mindustry.game.Team;
import mindustry.graphics.g3d.HexMesh;
import mindustry.graphics.g3d.HexSkyMesh;
import mindustry.graphics.g3d.MultiMesh;
import mindustry.maps.planet.SerpuloPlanetGenerator;
import mindustry.type.Planet;
import mindustry.world.meta.Attribute;
import mindustry.world.meta.Env;

public class EchoesPlanets {
    public static Planet trychte;

    public static void load() {
        trychte = new Planet("trychte", Planets.sun, 2f, 2){{
            generator = new SerpuloPlanetGenerator(); // Or your own generator
            meshLoader = () -> new HexMesh(this, 7);
            cloudMeshLoader = () -> new MultiMesh(
                    new HexSkyMesh(this, 2, 0.15f, 0.14f, 5, Color.valueOf("eba768").a(0.75f), 2, 0.42f, 1f, 0.43f),
                    new HexSkyMesh(this, 3, 0.6f, 0.15f, 5, Color.valueOf("eea293").a(0.75f), 2, 0.42f, 1.2f, 0.45f)
                );

            iconColor = Color.valueOf("5aa6ff");
            atmosphereColor = Color.valueOf("3db856");
            atmosphereRadIn = 0.03f;
            atmosphereRadOut = 0.4f;

            updateLighting = true;
            alwaysUnlocked = true;
            tidalLock = true;
            clearSectorOnLose = true;
            startSector = 50;
            atmosphereRadIn = 0.03f;
            atmosphereRadOut = 0.4f;
            orbitSpacing = 3f;
            totalRadius += 3.6f;
            lightSrcFrom = 0f;
            lightSrcTo = 1.0f;
            lightDstFrom = 0.0f;
            lightDstTo = 1.3f;
            defaultCore = Blocks.coreBastion;
            enemyBuildSpeedMultiplier = 0.4f;

            defaultAttributes.set(Attribute.heat, -0.8f);
            defaultAttributes.set(Attribute.light, -0.2f);
            unlockedOnLand.add(Blocks.coreBastion);
            defaultEnv = Env.underwater | Env.spores;
            
            campaignRuleDefaults.fog = true;
            campaignRuleDefaults.showSpawns = true;
            campaignRuleDefaults.rtsAI = true;

            ruleSetter = r -> {
                r.waveTeam = Team.blue;
                r.placeRangeCheck = false;
                r.showSpawns = true;
                r.fog = true;
                r.staticFog = true;
                r.lighting = true;
                r.coreDestroyClear = true;
                r.onlyDepositCore = false;
            };
        }};
    }
}
