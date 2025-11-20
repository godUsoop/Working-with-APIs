package service

import http.HttpClient
import model.Song

case class PlaylistService(client: HttpClient) {
    def getPlaylistSongs(playlistId: String): List[Song] = {
        val url = s"https://api.spotify.com/v1/playlists/$playlistId"
        val json = ujson.read(client.get(url))

        val items = json("tracks")("items").arr

        items.toList.map { item =>
            val track = item("track")
            val name = track("name").str
            val duration = track("duration_ms").num.toLong
            val artists = track("artists").arr.map(a => a("id").str).toList

            Song(name, duration, artists)
        }
    }
}