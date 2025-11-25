<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	<xsl:output method="xml" indent="yes"/>

	<xsl:template match="/">
		<ProductSet>

			<xsl:for-each select="Products/Product">

				<Product>
					
					<xsl:if test="ID">
						<ProductID>
							<xsl:value-of select="ID"/>
						</ProductID>
					</xsl:if>
					<xsl:if test="Name">
						<Name>
							<xsl:value-of select="Name"/>
						</Name>
					</xsl:if>
					<xsl:if test="Description">
						<Description>
							<xsl:value-of select="Description"/>
						</Description>
					</xsl:if>
					
					<xsl:if test="ReleaseDate">
						<ReleaseDate>
							<xsl:value-of select="ReleaseDate"/>
						</ReleaseDate>
					</xsl:if>
					<xsl:if test="Rating">
						<Rating>
							<xsl:value-of select="Rating"/>
						</Rating>
					</xsl:if>
					<xsl:if test="DiscontinuedDate">
						<DiscontinuedDate>
							<xsl:value-of select="DiscontinuedDate"/>
						</DiscontinuedDate>
					</xsl:if>
					<xsl:if test="Price">
						<Price>
							<xsl:value-of select="Price"/>
						</Price>
					</xsl:if>
					
					<xsl:if test="Supplier">
						<Supplier>
							<SupplierID>
								<xsl:value-of select="Supplier/Supplier/ID"/>
							</SupplierID>
							<Concurrency>
								<xsl:value-of select="Supplier/Supplier/Concurrency"/>
							</Concurrency>
							<Price>
								<xsl:value-of select="Supplier/Supplier/Price"/>
							</Price>
					
						</Supplier>
					</xsl:if>
				
				</Product>
			</xsl:for-each>

		</ProductSet>
	</xsl:template>

</xsl:stylesheet>
