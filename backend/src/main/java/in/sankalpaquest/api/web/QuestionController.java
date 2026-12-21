package in.sankalpaquest.api.web;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/api/questions")
public class QuestionController {
  private final JdbcTemplate jdbc;
  public QuestionController(JdbcTemplate jdbc) { this.jdbc = jdbc; }
  @GetMapping
  public List<Map<String,Object>> questions(@RequestParam(required=false) Long chapterId,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size) {
    int p=Math.max(0,page), s=Math.min(100,Math.max(1,size));
    String sql="SELECT q.id,q.chapter_id AS chapterId,c.title AS chapterTitle,q.question_text AS questionText,q.question_type AS questionType,q.marks,q.difficulty FROM questions q JOIN chapters c ON c.id=q.chapter_id WHERE q.status='PUBLISHED'";
    if (chapterId == null) return jdbc.queryForList(sql+" ORDER BY q.id LIMIT ? OFFSET ?",s,p*s);
    return jdbc.queryForList(sql+" AND q.chapter_id=? ORDER BY q.id LIMIT ? OFFSET ?",chapterId,s,p*s);
  }
  @GetMapping("/{id}")
  public Map<String,Object> question(@PathVariable Long id) {
    List<Map<String,Object>> rows=jdbc.queryForList("SELECT id,chapter_id AS chapterId,question_text AS questionText,question_type AS questionType,marks,difficulty FROM questions WHERE id=? AND status='PUBLISHED'",id);
    if(rows.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    return rows.get(0);
  }
  @GetMapping("/{id}/solution")
  public Map<String,Object> solution(@PathVariable Long id) {
    List<Map<String,Object>> rows=jdbc.queryForList("SELECT s.question_id AS questionId,s.solution_text AS solutionText,s.explanation FROM solutions s JOIN questions q ON q.id=s.question_id WHERE s.question_id=? AND s.status='PUBLISHED' AND q.status='PUBLISHED'",id);
    if(rows.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    return rows.get(0);
  }
}
