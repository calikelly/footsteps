package com.footstepsplugin.footsteps;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class FootstepsPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(FootstepsPlugin.class);
		RuneLite.main(args);
	}
}
