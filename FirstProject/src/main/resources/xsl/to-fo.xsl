<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
                xmlns:fo="http://www.w3.org/1999/XSL/Format"
                version="1.0">
    <xsl:output method="xml" indent="yes"/>

    <xsl:template match="/cinema">
        <fo:root>
            <fo:layout-master-set>
                <fo:simple-page-master master-name="A4" page-width="21cm" page-height="29.7cm" margin="1.5cm">
                    <fo:region-body/>
                </fo:simple-page-master>
            </fo:layout-master-set>

            <fo:page-sequence master-reference="A4">
                <fo:flow flow-name="xsl-region-body">
                    <fo:block font-size="18pt" font-weight="bold" space-after="8pt">
                        <xsl:value-of select="name"/> — Movies
                    </fo:block>
                    <fo:block space-after="3pt">City: <xsl:value-of select="city"/></fo:block>
                    <fo:block space-after="10pt">Screens: <xsl:value-of select="screens"/></fo:block>

                    <fo:table table-layout="fixed" width="100%">
                        <fo:table-column column-width="2.5cm"/>
                        <fo:table-column column-width="7cm"/>
                        <fo:table-column column-width="3cm"/>
                        <fo:table-column column-width="2.5cm"/>
                        <fo:table-column column-width="2.5cm"/>

                        <fo:table-header>
                            <fo:table-row font-weight="bold">
                                <fo:table-cell><fo:block>Code</fo:block></fo:table-cell>
                                <fo:table-cell><fo:block>Title</fo:block></fo:table-cell>
                                <fo:table-cell><fo:block>Genre</fo:block></fo:table-cell>
                                <fo:table-cell><fo:block>Duration</fo:block></fo:table-cell>
                                <fo:table-cell><fo:block>Rating</fo:block></fo:table-cell>
                            </fo:table-row>
                        </fo:table-header>

                        <fo:table-body>
                            <xsl:for-each select="movies/movie">
                                <fo:table-row>
                                    <fo:table-cell><fo:block><xsl:value-of select="code"/></fo:block></fo:table-cell>
                                    <fo:table-cell><fo:block><xsl:value-of select="title"/></fo:block></fo:table-cell>
                                    <fo:table-cell><fo:block><xsl:value-of select="genre"/></fo:block></fo:table-cell>
                                    <fo:table-cell><fo:block><xsl:value-of select="durationMin"/></fo:block></fo:table-cell>
                                    <fo:table-cell><fo:block><xsl:value-of select="rating"/></fo:block></fo:table-cell>
                                </fo:table-row>
                            </xsl:for-each>
                        </fo:table-body>
                    </fo:table>
                </fo:flow>
            </fo:page-sequence>
        </fo:root>
    </xsl:template>
</xsl:stylesheet>
