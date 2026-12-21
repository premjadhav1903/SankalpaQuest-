package in.sankalpaquest.api.web;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")
public class AcademicController {
  private final JdbcTemplate jdbc;
  public AcademicController(JdbcTemplate jdbc) { this.jdbc = jdbc; }
  @GetMapping("/boards")
  public List<Map<String,Object>> boards() { return jdbc.queryForList("SELECT id,code,name FROM boards ORDER BY name"); }
  @GetMapping("/classes")
  public List<Map<String,Object>> classes(@RequestParam(defaultValue="MSBSHSE") String boardCode) {
    return jdbc.queryForList("SELECT c.id,c.class_number AS classNumber,c.label FROM academic_classes c JOIN boards b ON b.id=c.board_id WHERE b.code=? ORDER BY c.class_number", boardCode);
  }
  @GetMapping("/streams")
  public List<Map<String,Object>> streams(@RequestParam Integer classNumber) {
    if (classNumber == 10) return List.of();
    return jdbc.queryForList("SELECT id,code,name FROM streams ORDER BY name");
  }
  @GetMapping("/subjects")
  public List<Map<String,Object>> subjects(@RequestParam Integer classNumber,@RequestParam(required=false) String streamCode) {
    String sql = "SELECT s.id,s.name,st.code AS streamCode FROM subjects s JOIN academic_classes c ON c.id=s.class_id LEFT JOIN streams st ON st.id=s.stream_id WHERE c.class_number=?";
    if (streamCode != null && !streamCode.isBlank()) return jdbc.queryForList(sql+" AND st.code=? ORDER BY s.name",classNumber,streamCode);
    return jdbc.queryForList(sql+" ORDER BY s.name",classNumber);
  }
  @GetMapping("/chapters")
  public List<Map<String,Object>> chapters(@RequestParam Long subjectId) {
    return jdbc.queryForList("SELECT id,chapter_number AS chapterNumber,title FROM chapters WHERE subject_id=? ORDER BY chapter_number NULLS LAST,id",subjectId);
  }
}
