package com.mentra.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;
import org.junit.Test;
import org.junit.runner.RunWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.mentra.dao.UserDAO;
import com.mentra.model.User;
import com.mentra.model.UserPreference;

@RunWith(MockitoJUnitRunner.class)
public class UserServiceImplTest {

    @Mock
    private UserDAO userDAO;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    public void updateUser_copiesIncomingPreferencesIntoExistingUser() {
        User existing = new User();
        existing.setUserId(1L);
        existing.setFirstName("Old");
        existing.setLastName("Name");
        existing.setEmail("old@example.com");

        UserPreference existingPrefs = new UserPreference(existing);
        existingPrefs.setTheme(UserPreference.Theme.LIGHT);
        existingPrefs.setFontSize(UserPreference.FontSize.MEDIUM);
        existingPrefs.setLanguage("en");
        existingPrefs.setNotificationsEnabled(true);
        existingPrefs.setTextToSpeechEnabled(false);
        existingPrefs.setHighContrastMode(false);
        existing.setUserPreference(existingPrefs);

        User incoming = new User();
        incoming.setUserId(1L);
        incoming.setFirstName("New");
        incoming.setLastName("Name2");
        incoming.setEmail("new@example.com");

        UserPreference incomingPrefs = new UserPreference(incoming);
        incomingPrefs.setTheme(UserPreference.Theme.DARK);
        incomingPrefs.setFontSize(UserPreference.FontSize.LARGE);
        incomingPrefs.setLanguage("ms");
        incomingPrefs.setNotificationsEnabled(false);
        incomingPrefs.setTextToSpeechEnabled(true);
        incomingPrefs.setHighContrastMode(true);
        incoming.setUserPreference(incomingPrefs);

        when(userDAO.findById(1L)).thenReturn(existing);
        when(userDAO.update(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User updated = userService.updateUser(incoming);

        assertNotNull(updated);
        assertEquals("New", updated.getFirstName());
        assertEquals("Name2", updated.getLastName());
        assertEquals("new@example.com", updated.getEmail());

        assertNotNull(updated.getUserPreference());
        assertEquals(UserPreference.Theme.DARK, updated.getUserPreference().getTheme());
        assertEquals(UserPreference.FontSize.LARGE, updated.getUserPreference().getFontSize());
        assertEquals("ms", updated.getUserPreference().getLanguage());
        assertEquals(Boolean.FALSE, updated.getUserPreference().getNotificationsEnabled());
        assertEquals(Boolean.TRUE, updated.getUserPreference().getTextToSpeechEnabled());
        assertEquals(Boolean.TRUE, updated.getUserPreference().getHighContrastMode());

        verify(userDAO).findById(1L);
        verify(userDAO).update(existing);
        verifyNoMoreInteractions(userDAO);
    }

    @Test
    public void updateUser_createsPreferencesWhenMissing() {
        User existing = new User();
        existing.setUserId(2L);
        existing.setUserPreference(null);

        User incoming = new User();
        incoming.setUserId(2L);
        UserPreference incomingPrefs = new UserPreference(incoming);
        incomingPrefs.setTheme(UserPreference.Theme.DARK);
        incoming.setUserPreference(incomingPrefs);

        when(userDAO.findById(2L)).thenReturn(existing);
        when(userDAO.update(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User updated = userService.updateUser(incoming);

        assertNotNull(updated.getUserPreference());
        assertEquals(UserPreference.Theme.DARK, updated.getUserPreference().getTheme());
        assertSame(updated, updated.getUserPreference().getUser());

        verify(userDAO).findById(2L);
        verify(userDAO).update(existing);
        verifyNoMoreInteractions(userDAO);
    }
}
