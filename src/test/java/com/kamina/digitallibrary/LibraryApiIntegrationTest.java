package com.kamina.digitallibrary;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

class LibraryApiIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void crudSearchBorrowAndReturnFlowWorks() throws Exception {
        String token = loginToken();
        String auth = "Bearer " + token;

        int userId = createUser(auth, "Test User", "test.user@example.com");
        createUserConflict(auth);
        int authorId = createAuthor(auth);
        int bookId = createBook(auth, authorId);

        mockMvc.perform(get("/books/search")
                        .header(HttpHeaders.AUTHORIZATION, auth)
                        .param("title", "Clean")
                        .param("author", "Test Author")
                        .param("year", "2024"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(bookId));

        mockMvc.perform(post("/books/{bookId}/borrow", bookId)
                        .header(HttpHeaders.AUTHORIZATION, auth)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"userId\":" + userId + "}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.disponible").value(false))
                .andExpect(jsonPath("$.usuarioPrestadoId").value(userId));

        mockMvc.perform(post("/books/{bookId}/borrow", bookId)
                        .header(HttpHeaders.AUTHORIZATION, auth)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"userId\":" + userId + "}"))
                .andExpect(status().isConflict());

        mockMvc.perform(post("/books/{bookId}/return", bookId)
                        .header(HttpHeaders.AUTHORIZATION, auth))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.disponible").value(true));

        mockMvc.perform(post("/books/{bookId}/return", bookId)
                        .header(HttpHeaders.AUTHORIZATION, auth))
                .andExpect(status().isConflict());

        mockMvc.perform(get("/books/{id}", 999999)
                        .header(HttpHeaders.AUTHORIZATION, auth))
                .andExpect(status().isNotFound());

        mockMvc.perform(post("/users")
                        .header(HttpHeaders.AUTHORIZATION, auth)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"\",\"email\":\"bad\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateBookWorks() throws Exception {
        String auth = "Bearer " + loginToken();
        int authorId = createAuthor(auth, "Update Author", "02/02/1980");
        int bookId = createBook(auth, authorId, "Old Title", 2000);

        mockMvc.perform(put("/books/{id}", bookId)
                        .header(HttpHeaders.AUTHORIZATION, auth)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titulo\":\"New Title\",\"anioPublicacion\":2001,\"autorId\":" + authorId + "}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("New Title"))
                .andExpect(jsonPath("$.anioPublicacion").value(2001));
    }

    private String loginToken() throws Exception {
        MvcResult result = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"admin\",\"password\":\"admin\"}"))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode json = objectMapper.readTree(result.getResponse().getContentAsString());
        return json.get("token").asText();
    }

    private int createUser(String auth, String name, String email) throws Exception {
        MvcResult result = mockMvc.perform(post("/users")
                        .header(HttpHeaders.AUTHORIZATION, auth)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"" + name + "\",\"email\":\"" + email + "\"}"))
                .andExpect(status().isCreated())
                .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString()).get("id").asInt();
    }

    private void createUserConflict(String auth) throws Exception {
        mockMvc.perform(post("/users")
                        .header(HttpHeaders.AUTHORIZATION, auth)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"Other\",\"email\":\"test.user@example.com\"}"))
                .andExpect(status().isConflict());
    }

    private int createAuthor(String auth) throws Exception {
        return createAuthor(auth, "Test Author", "01/01/1980");
    }

    private int createAuthor(String auth, String name, String birthDate) throws Exception {
        MvcResult result = mockMvc.perform(post("/authors")
                        .header(HttpHeaders.AUTHORIZATION, auth)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"" + name + "\",\"fechaNacimiento\":\"" + birthDate + "\"}"))
                .andExpect(status().isCreated())
                .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString()).get("id").asInt();
    }

    private int createBook(String auth, int authorId) throws Exception {
        return createBook(auth, authorId, "Clean Code Test", 2024);
    }

    private int createBook(String auth, int authorId, String title, int year) throws Exception {
        MvcResult result = mockMvc.perform(post("/books")
                        .header(HttpHeaders.AUTHORIZATION, auth)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titulo\":\"" + title + "\",\"anioPublicacion\":" + year + ",\"autorId\":" + authorId + "}"))
                .andExpect(status().isCreated())
                .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString()).get("id").asInt();
    }
}
