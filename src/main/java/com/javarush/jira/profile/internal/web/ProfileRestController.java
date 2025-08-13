package com.javarush.jira.profile.internal.web;

import com.javarush.jira.login.AuthUser;
import com.javarush.jira.profile.ProfileTo;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProfileRestController.class)
class ProfileRestControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private AbstractProfileController abstractProfileController;

    @Test
    void get_unauthorized() throws Exception {
        mvc.perform(get(ProfileRestController.REST_URL))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser
    void get_ok() throws Exception {
        ProfileTo to = new ProfileTo(1L, "Full Name", "email@test.com", "password", null);
        Mockito.when(abstractProfileController.get(eq(1L))).thenReturn(to);

        mvc.perform(get(ProfileRestController.REST_URL)
                        .requestAttr("authUser", new AuthUser(1L, "user", "pass", "ROLE_USER")))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.fullName").value("Full Name"));
    }

    @Test
    void update_unauthorized() throws Exception {
        mvc.perform(put(ProfileRestController.REST_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"fullName\":\"Name\",\"email\":\"email@test.com\",\"password\":\"pass\"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser
    void update_ok() throws Exception {
        mvc.perform(put(ProfileRestController.REST_URL)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"fullName\":\"New Name\",\"email\":\"email@test.com\",\"password\":\"pass\"}"))
                .andExpect(status().isNoContent());

        Mockito.verify(abstractProfileController)
                .update(any(ProfileTo.class), eq(1L));
    }
}
