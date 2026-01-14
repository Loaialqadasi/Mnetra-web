package com.mentra.controller;

import java.lang.reflect.Method;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;
import org.junit.Test;
import org.springframework.security.access.prepost.PreAuthorize;

public class AdminEndpointSecurityTest {

    @Test
    public void learningResourceAdminEndpoints_arePreAuthorizedForAdminRole() throws Exception {
        assertHasAdminPreAuth(LearningResourceController.class, "showAdminResources");
        assertHasAdminPreAuth(LearningResourceController.class, "showCreateResourceForm");
        assertHasAdminPreAuth(LearningResourceController.class, "createResource");
        assertHasAdminPreAuth(LearningResourceController.class, "showEditResourceForm");
        assertHasAdminPreAuth(LearningResourceController.class, "updateResource");
        assertHasAdminPreAuth(LearningResourceController.class, "deleteResource");
    }

    @Test
    public void feedbackAdminEndpoints_arePreAuthorizedForAdminRole() throws Exception {
        assertHasAdminPreAuth(FeedbackController.class, "showAdminFeedback");
        assertHasAdminPreAuth(FeedbackController.class, "respondToFeedback");
        assertHasAdminPreAuth(FeedbackController.class, "updateFeedbackStatus");
    }

    private static void assertHasAdminPreAuth(Class<?> controllerClass, String methodName) {
        Method[] methods = controllerClass.getDeclaredMethods();
        for (Method method : methods) {
            if (!method.getName().equals(methodName)) {
                continue;
            }
            PreAuthorize preAuthorize = method.getAnnotation(PreAuthorize.class);
            assertNotNull(controllerClass.getSimpleName() + "." + methodName + " must have @PreAuthorize", preAuthorize);
            assertEquals("hasRole('ADMIN')", preAuthorize.value());
            return;
        }
        fail("Method not found: " + controllerClass.getName() + "#" + methodName);
    }
}
