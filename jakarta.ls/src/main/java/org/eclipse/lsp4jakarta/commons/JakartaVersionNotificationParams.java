/*******************************************************************************
* Copyright (c) 2026 IBM Corporation and others.
*
* This program and the accompanying materials are made available under the
* terms of the Eclipse Public License v. 2.0 which is available at
* http://www.eclipse.org/legal/epl-2.0.
*
* SPDX-License-Identifier: EPL-2.0
*
* Contributors:
*     IBM Corporation - initial API and implementation
*******************************************************************************/
package org.eclipse.lsp4jakarta.commons;

import java.util.List;

/**
 * Parameters of the notification sent to the client when a Jakarta EE version
 * was applied to a project without asking the user.
 */
public class JakartaVersionNotificationParams {

    private String projectUri;

    private String version;

    private List<String> versions;

    private String message;

    public JakartaVersionNotificationParams() {}

    public JakartaVersionNotificationParams(String projectUri, String version, List<String> versions, String message) {
        this.projectUri = projectUri;
        this.version = version;
        this.versions = versions;
        this.message = message;
    }

    /**
     * Returns the project URI.
     *
     * @return the project URI
     */
    public String getProjectUri() {
        return projectUri;
    }

    /**
     * Set the project URI.
     *
     * @param projectUri the project URI
     */
    public void setProjectUri(String projectUri) {
        this.projectUri = projectUri;
    }

    /**
     * Returns the Jakarta EE version label that was applied.
     *
     * @return the applied version label
     */
    public String getVersion() {
        return version;
    }

    /**
     * Set the Jakarta EE version label that was applied.
     *
     * @param version the applied version label
     */
    public void setVersion(String version) {
        this.version = version;
    }

    /**
     * Returns the labels of the Jakarta EE versions detected in the project.
     *
     * @return the detected version labels
     */
    public List<String> getVersions() {
        return versions;
    }

    /**
     * Set the labels of the Jakarta EE versions detected in the project.
     *
     * @param versions the detected version labels
     */
    public void setVersions(List<String> versions) {
        this.versions = versions;
    }

    /**
     * Returns the message to show to the user.
     *
     * @return the message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Set the message to show to the user.
     *
     * @param message the message
     */
    public void setMessage(String message) {
        this.message = message;
    }
}
