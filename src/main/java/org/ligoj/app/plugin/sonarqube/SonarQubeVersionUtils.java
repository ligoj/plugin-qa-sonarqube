/*
 * Licensed under MIT (https://github.com/ligoj/ligoj/blob/master/LICENSE)
 */
package org.ligoj.app.plugin.sonarqube;

import java.util.List;

import org.apache.commons.lang3.Strings;
import org.ligoj.app.resource.plugin.AtlassianVersion;
import org.ligoj.app.resource.plugin.VersionUtils;

/**
 * Version utilities reading the SonarQube Server releases, such as "sqs-2026.6". The other products of the same Jira
 * project keep their own prefix, such as "sqcb-26.12" for the Community Build, and are ignored.
 */
class SonarQubeVersionUtils extends VersionUtils {

	/**
	 * Prefix of the SonarQube Server releases.
	 */
	private static final String SERVER_PREFIX = "sqs-";

	@Override
	protected AtlassianVersion getLatestReleasedVersion(final List<AtlassianVersion> versions) {
		versions.forEach(v -> v.setName(Strings.CS.removeStart(v.getName(), SERVER_PREFIX)));
		return super.getLatestReleasedVersion(versions);
	}
}
