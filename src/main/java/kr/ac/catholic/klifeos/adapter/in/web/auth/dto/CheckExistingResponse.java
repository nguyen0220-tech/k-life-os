package kr.ac.catholic.klifeos.adapter.in.web.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class CheckExistingResponse {
    private boolean exist;
}
