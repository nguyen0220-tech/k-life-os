package kr.ac.catholic.klifeos.commom.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class GraphQLResponse<T> {
    private List<T> data;
    private PageDetails page;

    public GraphQLResponse( List<T> data,  PageDetails page) {
        this.data = data;
        this.page = page;
    }
}