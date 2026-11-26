
package br.com.devstock.devstock.repository;

import br.com.devstock.devstock.entity.Notebook;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@DataJpaTest(properties = {
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
class NotebookIntegrationTest {

    @Container
    static PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:18.4");

    @DynamicPropertySource
    static void configurarBancoDeTeste(
            DynamicPropertyRegistry registry) {

        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private NotebookRepository notebookRepository;

    @Test
    void deveSalvarEConsultarNotebookNoPostgreSQL() {

        Notebook notebook = criarNotebook("SERIAL-TEST-001");

        notebook.setPatrimonio("PAT-TEST-001");

        Notebook notebookSalvo =
                notebookRepository.saveAndFlush(notebook);

        Optional<Notebook> resultado =
                notebookRepository.findBySerialNumber(
                        "SERIAL-TEST-001"
                );

        assertTrue(resultado.isPresent());
        assertNotNull(notebookSalvo.getId());

        assertEquals(
                "SERIAL-TEST-001",
                resultado.get().getSerialNumber()
        );

        assertEquals("Dell", resultado.get().getMarca());
        assertEquals("Latitude 5440", resultado.get().getModelo());
        assertEquals("DISPONIVEL", resultado.get().getStatus());
    }

    @Test
    void naoDevePermitirDoisNotebooksComMesmoSerialNumber() {

        Notebook primeiroNotebook =
                criarNotebook("SERIAL-DUPLICADO");

        Notebook segundoNotebook =
                criarNotebook("SERIAL-DUPLICADO");

        notebookRepository.saveAndFlush(primeiroNotebook);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> notebookRepository.saveAndFlush(segundoNotebook)
        );
    }

    private Notebook criarNotebook(String serialNumber) {

        Notebook notebook = new Notebook();

        notebook.setPatrimonio("PAT-TEST-001");
        notebook.setSerialNumber(serialNumber);
        notebook.setMarca("Dell");
        notebook.setModelo("Latitude 5440");
        notebook.setProcessador("Intel Core i5");
        notebook.setMemoriaRam("16GB");
        notebook.setArmazenamento("512GB SSD");
        notebook.setSistemaOperacional("Windows 11");
        notebook.setStatus("DISPONIVEL");
        notebook.setDataAquisicao(LocalDate.of(2025, 1, 10));
        notebook.setDataUltimaComunicacao(LocalDate.now());

        return notebook;
    }
    @Test
    void naoDevePermitirNotebookSemMarca() {

        Notebook notebook = criarNotebook("SERIAL-SEM-MARCA");

        notebook.setMarca(null);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> notebookRepository.saveAndFlush(notebook)
        );
    }
    @Test
    void naoDevePermitirNotebookSemModelo() {

        Notebook notebook = criarNotebook("SERIAL-SEM-MODELO");

        notebook.setModelo(null);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> notebookRepository.saveAndFlush(notebook)
        );
    }
    @Test
    void naoDevePermitirNotebookSemProcessador() {

        Notebook notebook = criarNotebook("SERIAL-SEM-PROCESSADOR");

        notebook.setProcessador(null);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> notebookRepository.saveAndFlush(notebook)
        );
    }
    @Test
    void naoDevePermitirNotebookSemMemoriaRam() {

        Notebook notebook = criarNotebook("SERIAL-SEM-MEMORIA");

        notebook.setMemoriaRam(null);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> notebookRepository.saveAndFlush(notebook)
        );
    }
    @Test
    void naoDevePermitirNotebookSemArmazenamento() {

        Notebook notebook = criarNotebook("SERIAL-SEM-ARMAZENAMENTO");

        notebook.setArmazenamento(null);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> notebookRepository.saveAndFlush(notebook)
        );
    }
    @Test
    void naoDevePermitirNotebookSemSistemaOperacional() {

        Notebook notebook = criarNotebook("SERIAL-SEM-SO");

        notebook.setSistemaOperacional(null);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> notebookRepository.saveAndFlush(notebook)
        );
    }
    @Test
    void naoDevePermitirNotebookSemStatus() {

        Notebook notebook = criarNotebook("SERIAL-SEM-STATUS");

        notebook.setStatus(null);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> notebookRepository.saveAndFlush(notebook)
        );
    }
    @Test
    void naoDevePermitirNotebookSemSerialNumber() {

        Notebook notebook = criarNotebook("SERIAL-SEM-NUMERO");

        notebook.setSerialNumber(null);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> notebookRepository.saveAndFlush(notebook)
        );
    }
    @Test
    void devePermitirNotebookSemPatrimonio() {

        Notebook notebook = criarNotebook("SERIAL-SEM-PATRIMONIO");

        notebook.setPatrimonio(null);

        Notebook salvo = notebookRepository.saveAndFlush(notebook);

        assertNotNull(salvo.getId());
        assertNull(salvo.getPatrimonio());
        assertEquals("SERIAL-SEM-PATRIMONIO", salvo.getSerialNumber());
    }
}
