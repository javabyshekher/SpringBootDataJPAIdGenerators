package in.ashokit.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "STUDENTS")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Student {
    @Id
   // @SequenceGenerator(name="myseq", sequenceName = "STUDENT_SEQUENCE", allocationSize = 3)
   // @GeneratedValue(generator = "myseq",  strategy = GenerationType.SEQUENCE)
   /* @TableGenerator(
            name = "gen1",
            table = "id_generator_table",
            pkColumnName = "id_pk",
            valueColumnName = "id_value",
            pkColumnValue = "stu_id",
            allocationSize = 3
    )
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "gen1")
    */
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "SID")
    private Integer studentId;

    @Column(name = "SNAME")
    private String studentName;

    private Integer marks;
}
