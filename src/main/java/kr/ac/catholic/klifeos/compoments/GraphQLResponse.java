package kr.ac.catholic.klifeos.compoments;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GraphQLResponse<T> {
    private T data;
    private PageDetails page;

    public GraphQLResponse( T data,  PageDetails page) {
        this.data = data;
        this.page = page;
    }
}