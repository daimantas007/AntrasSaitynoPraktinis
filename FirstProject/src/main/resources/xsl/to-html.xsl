<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="1.0">
    <xsl:output method="html" indent="yes" />

    <xsl:template match="/cinema">
        <html>
            <head>
                <title><xsl:value-of select="name"/> — Movies</title>
            </head>
            <body>
                <h1><xsl:value-of select="name"/></h1>
                <p><b>City:</b> <xsl:value-of select="city"/></p>
                <p><b>Address:</b> <xsl:value-of select="address"/></p>
                <p><b>Screens:</b> <xsl:value-of select="screens"/></p>
                <h2>Movies</h2>
                <table border="1" cellpadding="6">
                    <tr>
                        <th>Code</th><th>Title</th><th>Genre</th>
                        <th>Duration</th><th>Rating</th>
                    </tr>
                    <xsl:for-each select="movies/movie">
                        <tr>
                            <td><xsl:value-of select="code"/></td>
                            <td><xsl:value-of select="title"/></td>
                            <td><xsl:value-of select="genre"/></td>
                            <td><xsl:value-of select="durationMin"/></td>
                            <td><xsl:value-of select="rating"/></td>
                        </tr>
                    </xsl:for-each>
                </table>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
