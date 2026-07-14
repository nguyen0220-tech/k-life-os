package kr.ac.catholic.klifeos.compoments;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PageDetails {
    private int page;
    private int size;
    private boolean hasNext;
    private long totalElements;
    private int totalPages;
}
