package p21_optionals;

import p21_optionals.domain.Anime;
import p21_optionals.repositorio.AnimeRepository;

import java.util.List;
import java.util.Optional;

public class Main {
    public static void main() {
        //troca o nome de aot para boku no hero 2, se existir aot
        Optional<Anime> animeByTitle = AnimeRepository.findAnimeByTitle("Attack on Titan");
        animeByTitle.ifPresent(m -> m.setTitle("Boku no Hero 2"));
        System.out.println(animeByTitle);

        //cria o anime se nao existir
        Anime animeById = AnimeRepository.findAnimeById(3)
                .orElseThrow(IllegalArgumentException::new);
        AnimeRepository.findAnimeByTitle("Drifters")
                .orElseGet(() -> new Anime(3, "Drifters", 20));
    }
}
