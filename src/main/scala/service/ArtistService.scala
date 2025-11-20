package service

import http.HttpClient
import model.Artist

case class ArtistService(client: HttpClient) {
    def getArtist(id: String): Artist = {
        val url = s"https://api.spotify.com/v1/artists/$id"
        val json = ujson.read(client.get(url))

        val name = json("name").str
        val followers = json("followers")("total").num.toLong

        Artist(id, name, followers)
    }
}
