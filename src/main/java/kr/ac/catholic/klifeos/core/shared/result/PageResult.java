package kr.ac.catholic.klifeos.core.shared.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class PageResult<T> {
    private List<T> results;
    private int page;
    private int size;
    private boolean hasNext;
}
