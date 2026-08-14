package br.com.etecfer.etecfer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.etecfer.etecfer.entity.Curso;
import br.com.etecfer.etecfer.entity.Disciplina;
import br.com.etecfer.etecfer.entity.Professor;
import br.com.etecfer.etecfer.service.CursoService;
import br.com.etecfer.etecfer.service.DisciplinaService;
import br.com.etecfer.etecfer.service.ProfessorService;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;





@Controller
@RequestMapping("/disciplina")
public class DisciplinaController {

    // Injeção de dependências da service para a classe disciplina
    @Autowired
    private DisciplinaService disciplinaService;

    @Autowired
    private CursoService cursoService;

    @Autowired
    private ProfessorService professorService;

    // Método para salvar disciplina
    @PostMapping("/salvar")
    public String salvar (@ModelAttribute Disciplina disciplina) {
        disciplinaService.save(disciplina);
        
        return "redirect:/disciplina/listarDisciplina";
    }

    //Método para listar todos os alunos
    @GetMapping("/listarDisciplina")
    public String listar(Model model) {
        List<Disciplina> disciplina = disciplinaService.findAll();
        model.addAttribute("disciplina", disciplina);
        return "disciplina/listarDisciplina";
    }

    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("disciplina", new Disciplina());
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos", cursos);
        List<Professor> professores = professorService.findAll();
        model.addAttribute("professores", professores);
        return "disciplina/formularioDisciplina";

    }

    //metodo para excluir aluno
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Integer id) {
        disciplinaService.deleteById(id);
        return "redirect:/disciplina/listarDisciplina";
    }
    
    // Método para abrir o formulario de edição de aluno
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable("id") Integer id, Model model){
        Disciplina disciplina = disciplinaService.findById(id);
        model.addAttribute("disciplina", disciplina);
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos", cursos);
        List<Professor> professores = professorService.findAll();
        model.addAttribute("professores", professores);
        return "disciplina/formularioDisciplina";
    }
    
    
    
    
    
    
    
}

