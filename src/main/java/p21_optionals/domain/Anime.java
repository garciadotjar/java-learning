package p21_optionals.domain;

public class Anime {
    private Integer id;
    private String title;
    private int episodes;

    public Anime(Integer id, String title, int episodes) {
        this.id = id;
        this.title = title;
        this.episodes = episodes;
    }

    @Override
    public String toString() {
        return "Anime{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", episodes=" + episodes +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getEpisodes() {
        return episodes;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setEpisodes(int episodes) {
        this.episodes = episodes;
    }
}
