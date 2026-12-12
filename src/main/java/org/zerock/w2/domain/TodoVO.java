package org.zerock.w2.domain;

import lombok.*;
import java.time.LocalDate;

@Getter
@Builder
@ToString
// p138추가
@AllArgsConstructor
@NoArgsConstructor

public class TodoVO {

    private Long tno;

    private String title;

    private LocalDate dueDate;

    private boolean finished;

}