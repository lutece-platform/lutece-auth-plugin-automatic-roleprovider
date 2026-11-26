/*
 * Copyright (c) 2002-2026, City of Paris
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice
 *     and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice
 *     and the following disclaimer in the documentation and/or other materials
 *     provided with the distribution.
 *
 *  3. Neither the name of 'Mairie de Paris' nor 'Lutece' nor the names of its
 *     contributors may be used to endorse or promote products derived from
 *     this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 *
 * License 1.0
 */
package fr.paris.lutece.plugins.automaticroleprovider.resources;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.apache.commons.io.IOUtils;
import org.junit.jupiter.api.Test;

/**
 * The message bundles of the plugin: every key used by AutomaticRoleProvider is defined once, in the default (English) bundle as in the French one
 */
public class AutomaticRoleProviderMessagesTest
{
    private static final String PATH = "fr/paris/lutece/plugins/automaticroleprovider/resources/automaticroleprovider_messages";
    private static final String [ ] KEYS_USED = {
            "automaticRoleProvider.roleDescriptionMessage", "automaticRoleProvider.roleDescriptionMessageAutomatic",
            "automaticRoleProvider.roleDescriptionError"
    };

    private static List<String> keysOf( String strBundle ) throws IOException
    {
        List<String> listKeys = new ArrayList<>( );
        try ( InputStream in = AutomaticRoleProviderMessagesTest.class.getClassLoader( ).getResourceAsStream( strBundle + ".properties" ) )
        {
            for ( String strLine : IOUtils.readLines( in, StandardCharsets.ISO_8859_1 ) )
            {
                String strTrimmed = strLine.trim( );
                if ( !strTrimmed.isEmpty( ) && !strTrimmed.startsWith( "#" ) && strTrimmed.contains( "=" ) )
                {
                    listKeys.add( strTrimmed.substring( 0, strTrimmed.indexOf( '=' ) ).trim( ) );
                }
            }
        }
        return listKeys;
    }

    private static void checkBundle( String strBundle ) throws IOException
    {
        List<String> listKeys = keysOf( strBundle );
        Set<String> setKeys = new HashSet<>( listKeys );
        assertEquals( setKeys.size( ), listKeys.size( ), strBundle + ": a key is declared twice " + listKeys );
        for ( String strKey : KEYS_USED )
        {
            assertTrue( setKeys.contains( strKey ), strBundle + ": missing key " + strKey );
        }
    }

    @Test
    public void testDefaultBundle( ) throws IOException
    {
        checkBundle( PATH );
    }

    @Test
    public void testFrenchBundle( ) throws IOException
    {
        checkBundle( PATH + "_fr" );
    }
}
