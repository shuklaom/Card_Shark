package main.java.com.cardshark.game;

import java.util.UUID;

public class IdContainer
{
	UUID[] ids = new UUID[2];
	
	public IdContainer(UUID playerId1, UUID playerId2) 
	{
		ids[0] = playerId1;
		ids[1] = playerId2;
	}
			
	public boolean matchTo(IdContainer o)
	{
		boolean[] match = new boolean[2];
		for (UUID id : ids)
		{
			if (o.ids[0].compareTo(id) == 0)
			{
				match[0] = true;
			}
		}
		for (UUID id : ids)
		{
			if (o.ids[1].compareTo(id) == 0)
			{
				match[1] = true;
			}
		}
		return match[0] && match[1];
	}

	@Override
	public int hashCode()
	{
		return ids[0].hashCode() + ids[1].hashCode();
	}

	@Override
	public boolean equals(Object obj)
	{
		if (this == obj)
		{
			return true;
		}
		if (obj == null)
		{
			return false;
		}
		if (getClass() != obj.getClass())
		{
			return false;
		}
		IdContainer other = (IdContainer) obj;
		if (matchTo(other))
		{
			return true;
		}
		return false;
	}
}
