package com.ventalen.motivo;

import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.ventalen.exception.ErrorMotivoInexistente;
import com.ventalen.security.JwtAuthFilter;

@WebMvcTest(value = MotivoController.class,
        excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = JwtAuthFilter.class))
@AutoConfigureMockMvc(addFilters = false)
class MotivoControllerTest {

    private static final String URL = "/ventalen/motivos";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MotivoService motivoService;

    @MockitoBean
    private MotivoMapper motivoMapper;

    @Test
    void test01_sePuedeEliminarUnMotivo() throws Exception {
        mockMvc.perform(delete(URL + "/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void test02_noSePuedeEliminarUnMotivoInexistente() throws Exception {
        doThrow(new ErrorMotivoInexistente(99L)).when(motivoService).eliminar(99L);

        mockMvc.perform(delete(URL + "/99"))
                .andExpect(status().isNotFound());
    }
}
