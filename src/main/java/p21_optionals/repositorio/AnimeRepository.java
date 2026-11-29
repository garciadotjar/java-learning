package p21_optionals.repositorio;

import p21_optionals.domain.Anime;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class AnimeRepository {
    private static List<Anime> animes = List.of(
            new Anime(1, "Attack on Titan", 94),
            new Anime(2, "Death Note", 34)
    );

    public static Optional<Anime> findAnimeById(Integer id){
        return findAnimeBy(a -> a.getId().equals(id));

    }

    public static Optional<Anime> findAnimeByTitle(String title){
        return findAnimeBy(a -> a.getTitle().equals(title));
    }

    private static Optional<Anime> findAnimeBy(Predicate<Anime> predicate){
        Anime found = null;
        for(Anime anime : animes){
            if(predicate.test(anime)){
                found = anime;
            }
        }
        return Optional.ofNullable(found);
    }
}
