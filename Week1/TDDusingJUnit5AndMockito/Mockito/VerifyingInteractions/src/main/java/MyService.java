package Week1.TDDusingJUnit5AndMockito.Mockito.VerifyingInteractions.src.main.java;

public class MyService {

    private ExternalApi api;

    public MyService(ExternalApi api) {

        this.api = api;

    }

    public String fetchData() {

        return api.getData();

    }

}
