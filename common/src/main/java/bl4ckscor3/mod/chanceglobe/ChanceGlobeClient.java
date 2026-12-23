package bl4ckscor3.mod.chanceglobe;

import bl4ckscor3.mod.chanceglobe.client.ChanceGlobeRenderer;
import bl4ckscor3.mod.chanceglobe.lib.ClientPlatform;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;

public class ChanceGlobeClient {
	private static ClientPlatform platform;

	@SuppressWarnings("rawtypes")
	public synchronized static void initialize(ClientPlatform platform) {
		if (ChanceGlobeClient.platform != null) {
			throw new IllegalArgumentException(ChanceGlobe.MODID + " client platform has already been initialized");
		}

		ChanceGlobeClient.platform = platform;
		platform.register(ClientRegistries.BLOCK_ENTITY_RENDERER, () -> (BlockEntityRendererProvider) ChanceGlobeRenderer::new, "chance_globe");
	}

	public static ClientPlatform platform() {
		return platform;
	}
}
