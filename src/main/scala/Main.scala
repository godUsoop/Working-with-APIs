import http.SpotifyHttpClient
import service.{ArtistService, PlaylistService}

object Main {
    def main(args: Array[String]): Unit = {
        val token = sys.env.getOrElse("SPOTIFY_TOKEN", throw new Exception("Missing SPOTIFY_TOKEN env variable"))
        val playlistId = "5Rrf7mqN8uus2AaQQQNdc1"

        val client = SpotifyHttpClient(token)

        val playlistService = PlaylistService(client)
        val artistService = ArtistService(client)

        val songs = playlistService.getPlaylistSongs(playlistId)

        val top10 = songs.sortBy(-_.durationMs).take(10)

        println("============ Part 1 ============")
        top10.foreach(s => println(s"${s.name}, ${s.durationMs}"))

        val artistIds = top10.flatMap(_.artistIds).distinct

        val artists = artistIds.map(artistService.getArtist)

        val sorted = artists.sortBy(a => -a.followers)

        println("============ Part 2 ============")
        sorted.foreach(a => println(s"${a.name} : ${a.followers}"))
    }
}