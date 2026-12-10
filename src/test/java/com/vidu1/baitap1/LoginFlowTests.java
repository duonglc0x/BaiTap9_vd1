package com.vidu1.baitap1;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import com.vidu1.baitap1.repository.UserRepository;
import com.vidu1.baitap1.service.UserService;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:loginflow;DB_CLOSE_DELAY=-1")
@AutoConfigureMockMvc
class LoginFlowTests {
    @Autowired MockMvc mvc;
    @Autowired UserRepository users;
    @Autowired UserService userService;

    @Test
    void loginPageIsPublicAndHomeRequiresLogin() throws Exception {
        mvc.perform(get("/login"))
            .andExpect(status().isOk())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Username hoặc Email")));
        mvc.perform(get("/"))
            .andExpect(status().is3xxRedirection());
    }

    @Test
    void usernameAndEmailBothAuthenticate() throws Exception {
        MvcResult login = mvc.perform(formLogin().user("user01").password("123456"))
            .andExpect(authenticated().withUsername("user01"))
            .andReturn();
        mvc.perform(get("/").session((MockHttpSession) login.getRequest().getSession()))
            .andExpect(status().isOk())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Lê Châu Dưỡng")))
            .andExpect(content().string(org.hamcrest.Matchers.containsString("ROLE_USER")));
        mvc.perform(formLogin().user("user01@gmail.com").password("123456"))
            .andExpect(authenticated().withUsername("user01"));
        mvc.perform(formLogin().user("user01").password("wrong"))
            .andExpect(unauthenticated());
    }

    @Test
    void userMapperIncludesRole() {
        long id = users.findByUsername("user01").orElseThrow().getId();
        assertThat(userService.findById(id).roleName()).isEqualTo("ROLE_USER");
    }
}
