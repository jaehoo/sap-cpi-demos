<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="2.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
	xmlns:a="http://www.w3.org/2005/Atom"
	xmlns:d="http://schemas.microsoft.com/ado/2007/08/dataservices"
	xmlns:m="http://schemas.microsoft.com/ado/2007/08/dataservices/metadata"
	exclude-result-prefixes="a d m">
	
	<xsl:output method="xml" indent="yes"/>
	
	<!-- Match the root 'entry' element -->
	<xsl:template match="a:entry">
		<Suppliers>
			<Supplier>
				<Address>
					<State><xsl:value-of select="a:content/m:properties/d:Address/d:State"/></State>
					<ZipCode><xsl:value-of select="a:content/m:properties/d:Address/d:ZipCode"/></ZipCode>
					<Street><xsl:value-of select="a:content/m:properties/d:Address/d:Street"/></Street>
					<Country><xsl:value-of select="a:content/m:properties/d:Address/d:Country"/></Country>
					<City><xsl:value-of select="a:content/m:properties/d:Address/d:City"/></City>
				</Address>
				<Concurrency><xsl:value-of select="a:content/m:properties/d:Concurrency"/></Concurrency>
				<ID><xsl:value-of select="a:content/m:properties/d:ID"/></ID>
				<Name><xsl:value-of select="a:content/m:properties/d:Name"/></Name>
			</Supplier>
		</Suppliers>
	</xsl:template>
	
</xsl:stylesheet>
