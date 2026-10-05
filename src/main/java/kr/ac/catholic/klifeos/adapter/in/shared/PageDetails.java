package kr.ac.catholic.klifeos.adapter.in.shared;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PageDetails {
    private int page;
    private int size;
    private boolean hasNext;
    private long totalElements;
    private int totalPages;

    public PageDetails(int page, int size, boolean hasNext) {
        this.page = page;
        this.size = size;
        this.hasNext = hasNext;
    }
}
